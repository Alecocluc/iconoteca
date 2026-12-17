package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneFooterArrowDown24: ImageVector
    get() {
        if (_PhoneFooterArrowDown24 != null) {
            return _PhoneFooterArrowDown24!!
        }
        _PhoneFooterArrowDown24 = ImageVector.Builder(
            name = "PhoneFooterArrowDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4.25f)
                curveTo(18f, 3.01f, 17f, 2f, 15.75f, 2f)
                horizontalLineToRelative(-7.5f)
                curveTo(7.01f, 2f, 6f, 3f, 6f, 4.25f)
                verticalLineToRelative(15.5f)
                curveTo(6f, 20.99f, 7f, 22f, 8.25f, 22f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(4.25f)
                close()
                moveToRelative(-9.5f, 14f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, 1.5f)
                horizontalLineToRelative(-5.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, -0.75f)
                close()
                moveTo(12f, 16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, -0.23f)
                lineToRelative(-2.45f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.07f, -1.04f)
                lineToRelative(1.16f, 1.18f)
                verticalLineTo(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3.71f)
                lineToRelative(1.27f, -1.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.08f)
                lineToRelative(-2.55f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, 0.21f)
                close()
            }
        }.build()
        return _PhoneFooterArrowDown24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneFooterArrowDown24: ImageVector? = null
