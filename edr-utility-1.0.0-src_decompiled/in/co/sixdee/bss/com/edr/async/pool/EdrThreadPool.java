/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  in.co.sixdee.bss.om.model.dto.OrderFlowContext
 */
package in.co.sixdee.bss.com.edr.async.pool;

import in.co.sixdee.bss.com.edr.async.worker.EdrWritingWorker;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import java.util.LinkedList;

public class EdrThreadPool {
    private String threadName = null;
    private LinkedList<OrderFlowContext> tasList = new LinkedList();
    private EdrWritingWorker[] workers = null;
    private int workerCount;

    public EdrThreadPool(int workerCount, String name) {
        this.threadName = name;
        this.workerCount = Math.max(1, workerCount);
        this.createPool();
    }

    private void createPool() {
        this.workers = new EdrWritingWorker[this.workerCount];
        for (int i = 0; i < this.workerCount; ++i) {
            boolean isThreadCreated = false;
            do {
                try {
                    this.workers[i] = new EdrWritingWorker(this.tasList, i, this.threadName);
                    this.workers[i].start();
                    isThreadCreated = true;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            } while (!isThreadCreated);
        }
    }

    public int getWorkerCount() {
        if (this.workers == null) {
            return 0;
        }
        return this.workers.length;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void addTask(OrderFlowContext task) {
        LinkedList<OrderFlowContext> linkedList = this.tasList;
        synchronized (linkedList) {
            this.tasList.addLast(task);
            this.tasList.notify();
        }
    }

    public void shutdown() {
        for (int i = 0; i < this.workerCount; ++i) {
            this.workers[i].shutdown();
        }
    }
}

