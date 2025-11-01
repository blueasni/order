/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  in.co.sixdee.bss.om.model.dto.OrderFlowContext
 */
package in.co.sixdee.bss.com.edr.async.worker;

import in.co.sixdee.bss.com.edr.EdrWritingService;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import java.util.LinkedList;

public class EdrWritingWorker
extends Thread {
    private final LinkedList<OrderFlowContext> taskList;
    private String name;
    private boolean flag = true;

    public EdrWritingWorker(LinkedList<OrderFlowContext> taskList, int threadNo, String name) {
        super(name + "-" + threadNo);
        this.taskList = taskList;
        this.name = name + "-" + threadNo;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        OrderFlowContext orderFlowContext = null;
        while (this.flag) {
            LinkedList<OrderFlowContext> linkedList = this.taskList;
            synchronized (linkedList) {
                while (true) {
                    if (!this.taskList.isEmpty()) {
                        orderFlowContext = this.taskList.removeFirst();
                        break;
                    }
                    try {
                        this.taskList.wait();
                    }
                    catch (InterruptedException e) {
                        // empty catch block
                        break;
                    }
                }
            }
            if (orderFlowContext == null) continue;
            EdrWritingService.INSTANCE.createEdr(orderFlowContext);
        }
    }

    public void shutdown() {
        this.flag = false;
        this.interrupt();
    }
}

