package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneCheckmark16: ImageVector
    get() {
        if (_PhoneCheckmark16 != null) {
            return _PhoneCheckmark16!!
        }
        _PhoneCheckmark16 = ImageVector.Builder(
            name = "PhoneCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 1.5f, -0.2f)
                verticalLineToRelative(2.45f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-4.5f)
                curveTo(4.78f, 15f, 4f, 14.22f, 4f, 13.25f)
                verticalLineTo(2.75f)
                curveTo(4f, 1.78f, 4.78f, 1f, 5.75f, 1f)
                horizontalLineToRelative(1.59f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 3.16f, 10f)
                close()
                moveTo(7f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(8f, -6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(9.5f, 6.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _PhoneCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneCheckmark16: ImageVector? = null
