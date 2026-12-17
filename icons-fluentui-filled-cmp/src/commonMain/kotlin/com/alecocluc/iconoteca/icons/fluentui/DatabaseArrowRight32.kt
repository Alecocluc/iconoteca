package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseArrowRight32: ImageVector
    get() {
        if (_DatabaseArrowRight32 != null) {
            return _DatabaseArrowRight32!!
        }
        _DatabaseArrowRight32 = ImageVector.Builder(
            name = "DatabaseArrowRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 14f)
                curveToRelative(3.26f, 0f, 6.3f, -0.6f, 8.6f, -1.64f)
                curveToRelative(0.83f, -0.38f, 1.67f, -0.87f, 2.4f, -1.48f)
                verticalLineToRelative(4.33f)
                arcToRelative(9f, 9f, 0f, false, false, -9.76f, 14.76f)
                curveToRelative(-0.4f, 0.02f, -0.82f, 0.03f, -1.24f, 0.03f)
                curveToRelative(-6.08f, 0f, -11f, -2.24f, -11f, -5f)
                verticalLineTo(10.88f)
                curveToRelative(0.73f, 0.61f, 1.57f, 1.1f, 2.4f, 1.48f)
                arcTo(21.33f, 21.33f, 0f, false, false, 16f, 14f)
                close()
                moveTo(5f, 7f)
                curveToRelative(0f, -2.76f, 4.92f, -5f, 11f, -5f)
                reflectiveCurveToRelative(11f, 2.24f, 11f, 5f)
                reflectiveCurveToRelative(-4.92f, 5f, -11f, 5f)
                reflectiveCurveTo(5f, 9.76f, 5f, 7f)
                close()
                moveToRelative(26f, 16.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 15f, 0f)
                close()
                moveToRelative(-12.25f, -1f)
                horizontalLineToRelative(7.69f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(4f, 4f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(26.44f, 24f)
                horizontalLineToRelative(-7.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _DatabaseArrowRight32!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseArrowRight32: ImageVector? = null
