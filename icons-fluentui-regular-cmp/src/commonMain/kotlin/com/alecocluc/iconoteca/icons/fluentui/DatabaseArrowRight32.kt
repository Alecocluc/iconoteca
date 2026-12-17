package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DatabaseArrowRight32: ImageVector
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
                moveTo(27f, 7f)
                curveToRelative(0f, -2.76f, -4.92f, -5f, -11f, -5f)
                reflectiveCurveTo(5f, 4.24f, 5f, 7f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 2.76f, 4.92f, 5f, 11f, 5f)
                curveToRelative(0.42f, 0f, 0.83f, -0.01f, 1.24f, -0.03f)
                arcTo(9.04f, 9.04f, 0f, false, true, 15.7f, 28f)
                curveToRelative(-2.7f, -0.04f, -5.03f, -0.55f, -6.65f, -1.29f)
                curveTo(7.19f, 25.87f, 7f, 25.11f, 7f, 25f)
                verticalLineTo(9.88f)
                curveTo(9f, 11.16f, 12.28f, 12f, 16f, 12f)
                curveToRelative(3.72f, 0f, 7f, -0.84f, 9f, -2.12f)
                verticalLineToRelative(4.74f)
                curveToRelative(0.7f, 0.12f, 1.37f, 0.32f, 2f, 0.59f)
                verticalLineTo(7f)
                close()
                moveToRelative(-2f, 0f)
                curveToRelative(0f, 0.11f, -0.2f, 0.87f, -2.05f, 1.71f)
                arcTo(17.4f, 17.4f, 0f, false, true, 16f, 10f)
                arcToRelative(17.4f, 17.4f, 0f, false, true, -6.95f, -1.29f)
                curveTo(7.19f, 7.87f, 7f, 7.11f, 7f, 7f)
                curveToRelative(0f, -0.11f, 0.2f, -0.87f, 2.05f, -1.71f)
                arcTo(17.4f, 17.4f, 0f, false, true, 16f, 4f)
                curveToRelative(2.82f, 0f, 5.27f, 0.52f, 6.95f, 1.29f)
                curveTo(24.81f, 6.13f, 25f, 6.89f, 25f, 7f)
                close()
                moveToRelative(6f, 16.5f)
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
