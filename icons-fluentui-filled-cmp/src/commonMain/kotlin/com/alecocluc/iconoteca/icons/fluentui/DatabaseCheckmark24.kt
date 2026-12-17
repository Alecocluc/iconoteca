package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseCheckmark24: ImageVector
    get() {
        if (_DatabaseCheckmark24 != null) {
            return _DatabaseCheckmark24!!
        }
        _DatabaseCheckmark24 = ImageVector.Builder(
            name = "DatabaseCheckmark24",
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
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3.65f, 3.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _DatabaseCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseCheckmark24: ImageVector? = null
