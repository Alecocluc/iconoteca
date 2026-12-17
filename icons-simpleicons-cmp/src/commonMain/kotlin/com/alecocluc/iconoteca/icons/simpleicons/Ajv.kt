package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ajv: ImageVector
    get() {
        if (_Ajv != null) {
            return _Ajv!!
        }
        _Ajv = ImageVector.Builder(
            name = "Ajv",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.705f, 4.718f)
                arcToRelative(980.02f, 980.02f, 0f, false, true, 1.211f, 3.19f)
                lineToRelative(2.962f, 7.886f)
                curveToRelative(0.198f, 0.526f, -0.054f, 1.17f, -0.583f, 1.366f)
                curveToRelative(-0.311f, 0.116f, -0.655f, 0.06f, -0.926f, -0.11f)
                lineToRelative(-1.454f, 1.418f)
                curveToRelative(0.81f, 0.775f, 1.985f, 1.034f, 3.116f, 0.614f)
                curveToRelative(1.602f, -0.593f, 2.387f, -2.416f, 1.79f, -4.008f)
                lineTo(10.984f, 4.718f)
                close()
                moveToRelative(4.153f, 0.013f)
                lineToRelative(4.57f, 11.72f)
                lineToRelative(1.924f, 0.008f)
                lineTo(24f, 4.783f)
                lineToRelative(-2.404f, -0.011f)
                lineToRelative(-3.193f, 8.832f)
                lineToRelative(-3.141f, -8.861f)
                close()
                moveToRelative(-8.309f, 0.013f)
                lineTo(0f, 16.421f)
                lineToRelative(2.354f, 0.01f)
                lineToRelative(1.092f, -2.91f)
                lineToRelative(4.112f, 0.019f)
                lineToRelative(1.08f, 2.92f)
                lineToRelative(2.355f, 0.012f)
                lineTo(6.572f, 4.754f)
                close()
                moveToRelative(0.999f, 2.592f)
                lineTo(7.15f, 11.94f)
                lineToRelative(-3.316f, -0.016f)
                close()
            }
        }.build()
        return _Ajv!!
    }

@Suppress("ObjectPropertyName")
private var _Ajv: ImageVector? = null
