package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseSearch32: ImageVector
    get() {
        if (_DatabaseSearch32 != null) {
            return _DatabaseSearch32!!
        }
        _DatabaseSearch32 = ImageVector.Builder(
            name = "DatabaseSearch32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 7f)
                curveToRelative(0f, -2.76f, 4.92f, -5f, 11f, -5f)
                reflectiveCurveToRelative(11f, 2.24f, 11f, 5f)
                reflectiveCurveToRelative(-4.92f, 5f, -11f, 5f)
                reflectiveCurveTo(5f, 9.76f, 5f, 7f)
                close()
                moveToRelative(11f, 7f)
                curveToRelative(3.26f, 0f, 6.3f, -0.6f, 8.6f, -1.64f)
                curveToRelative(0.83f, -0.38f, 1.67f, -0.87f, 2.4f, -1.48f)
                verticalLineToRelative(5.53f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -5.94f, 13.03f)
                curveToRelative(-1.52f, 0.36f, -3.24f, 0.56f, -5.06f, 0.56f)
                curveToRelative(-6.08f, 0f, -11f, -2.24f, -11f, -5f)
                verticalLineTo(10.88f)
                curveToRelative(0.73f, 0.61f, 1.57f, 1.1f, 2.4f, 1.48f)
                arcTo(21.33f, 21.33f, 0f, false, false, 16f, 14f)
                close()
                moveToRelative(6f, 14f)
                curveToRelative(1.3f, 0f, 2.5f, -0.41f, 3.48f, -1.1f)
                lineToRelative(3.31f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-3.32f, -3.32f)
                arcTo(6f, 6f, 0f, true, false, 22f, 28f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _DatabaseSearch32!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseSearch32: ImageVector? = null
