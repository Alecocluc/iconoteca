package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseArrowRight24: ImageVector
    get() {
        if (_DatabaseArrowRight24 != null) {
            return _DatabaseArrowRight24!!
        }
        _DatabaseArrowRight24 = ImageVector.Builder(
            name = "DatabaseArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 10f)
                curveToRelative(4.42f, 0f, 8f, -1.8f, 8f, -4f)
                reflectiveCurveToRelative(-3.58f, -4f, -8f, -4f)
                reflectiveCurveToRelative(-8f, 1.8f, -8f, 4f)
                reflectiveCurveToRelative(3.58f, 4f, 8f, 4f)
                close()
                moveToRelative(6.33f, 0.17f)
                curveToRelative(0.59f, -0.3f, 1.17f, -0.67f, 1.67f, -1.12f)
                verticalLineToRelative(2.45f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -7.2f, 10.48f)
                lineTo(12f, 22f)
                curveToRelative(-4.42f, 0f, -8f, -1.8f, -8f, -4f)
                verticalLineTo(9.05f)
                curveToRelative(0.5f, 0.45f, 1.08f, 0.83f, 1.67f, 1.12f)
                curveToRelative(1.7f, 0.85f, 3.94f, 1.33f, 6.33f, 1.33f)
                curveToRelative(2.4f, 0f, 4.63f, -0.48f, 6.33f, -1.33f)
                close()
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(-3f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(19.29f, 17f)
                horizontalLineTo(14.5f)
                close()
            }
        }.build()
        return _DatabaseArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseArrowRight24: ImageVector? = null
