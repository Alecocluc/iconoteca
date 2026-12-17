package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DatabaseArrowRight16: ImageVector
    get() {
        if (_DatabaseArrowRight16 != null) {
            return _DatabaseArrowRight16!!
        }
        _DatabaseArrowRight16 = ImageVector.Builder(
            name = "DatabaseArrowRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.02f)
                verticalLineToRelative(7.48f)
                curveToRelative(0f, 0.48f, 0.96f, 1.13f, 2.54f, 1.39f)
                curveToRelative(0.2f, 0.39f, 0.43f, 0.75f, 0.7f, 1.08f)
                curveTo(4.78f, 14.8f, 3f, 13.8f, 3f, 12.5f)
                verticalLineToRelative(-9f)
                curveTo(3f, 2.08f, 5.15f, 1f, 8f, 1f)
                reflectiveCurveToRelative(5f, 1.08f, 5f, 2.5f)
                verticalLineToRelative(2.7f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1f, -0.18f)
                verticalLineToRelative(-1f)
                arcTo(7.4f, 7.4f, 0f, false, true, 8f, 6f)
                arcToRelative(7.4f, 7.4f, 0f, false, true, -4f, -0.98f)
                close()
                moveToRelative(8f, -1.52f)
                curveTo(12f, 2.89f, 10.44f, 2f, 8f, 2f)
                reflectiveCurveToRelative(-4f, 0.89f, -4f, 1.5f)
                reflectiveCurveTo(5.56f, 5f, 8f, 5f)
                reflectiveCurveToRelative(4f, -0.89f, 4f, -1.5f)
                close()
                moveTo(11.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(2.35f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(12.29f, 11f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _DatabaseArrowRight16!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseArrowRight16: ImageVector? = null
