package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseArrowRight16: ImageVector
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
                moveTo(3f, 12.5f)
                curveToRelative(0f, 1.3f, 1.78f, 2.3f, 4.24f, 2.47f)
                arcTo(5.48f, 5.48f, 0f, false, true, 8.35f, 7f)
                lineTo(8f, 7f)
                curveToRelative(-2.14f, 0f, -3.94f, -0.59f, -5f, -1.51f)
                verticalLineToRelative(7.01f)
                close()
                moveToRelative(10f, -9f)
                curveTo(13f, 4.88f, 10.76f, 6f, 8f, 6f)
                reflectiveCurveTo(3f, 4.88f, 3f, 3.5f)
                reflectiveCurveTo(5.24f, 1f, 8f, 1f)
                reflectiveCurveToRelative(5f, 1.12f, 5f, 2.5f)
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
