package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.Vscode: ImageVector
    get() {
        if (_Vscode != null) {
            return _Vscode!!
        }
        _Vscode = ImageVector.Builder(
            name = "Vscode",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.434f, 1.72887f)
                lineTo(12.14f, 0.144875f)
                curveTo(12.002f, 0.078875f, 11.855f, 0.046875f, 11.709f, 0.046875f)
                curveTo(11.353f, 0.046875f, 11.18f, 0.211875f, 11.155f, 0.228875f)
                curveTo(11.073f, 0.270875f, 11.005f, 0.337875f, 11.004f, 0.338875f)
                lineTo(4.698f, 6.08888f)
                lineTo(1.951f, 4.00488f)
                curveTo(1.832f, 3.91388f, 1.69f, 3.86987f, 1.548f, 3.86987f)
                curveTo(1.387f, 3.86987f, 1.226f, 3.92788f, 1.1f, 4.04288f)
                lineTo(0.219f, 4.84387f)
                curveTo(0.074f, 4.97587f, 0.001f, 5.15688f, 0.001f, 5.33687f)
                curveTo(0.001f, 5.51687f, 0.073f, 5.69688f, 0.218f, 5.82888f)
                lineTo(2.6f, 8.00088f)
                lineTo(0.217f, 10.1719f)
                curveTo(0.072f, 10.3039f, 0f, 10.4839f, 0f, 10.6639f)
                curveTo(0f, 10.8439f, 0.073f, 11.0249f, 0.218f, 11.1569f)
                lineTo(1.099f, 11.9579f)
                curveTo(1.226f, 12.0729f, 1.386f, 12.1309f, 1.547f, 12.1309f)
                curveTo(1.688f, 12.1309f, 1.83f, 12.0859f, 1.95f, 11.9959f)
                lineTo(4.697f, 9.91187f)
                lineTo(11.003f, 15.6619f)
                curveTo(11.003f, 15.6619f, 11.072f, 15.7299f, 11.155f, 15.7719f)
                curveTo(11.179f, 15.7889f, 11.353f, 15.9529f, 11.709f, 15.9529f)
                curveTo(11.855f, 15.9529f, 12.003f, 15.9209f, 12.141f, 15.8549f)
                lineTo(15.435f, 14.2709f)
                curveTo(15.781f, 14.1049f, 16.001f, 13.7539f, 16.001f, 13.3699f)
                verticalLineTo(2.62888f)
                curveTo(16.001f, 2.24487f, 15.781f, 1.89488f, 15.435f, 1.72787f)
                lineTo(15.434f, 1.72887f)
                close()
                moveTo(7.217f, 7.99988f)
                lineTo(12.002f, 4.36987f)
                verticalLineTo(11.6299f)
                lineTo(7.217f, 7.99988f)
                close()
            }
        }.build()
        return _Vscode!!
    }

@Suppress("ObjectPropertyName")
private var _Vscode: ImageVector? = null
