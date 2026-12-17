package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.InprivateAccount24: ImageVector
    get() {
        if (_InprivateAccount24 != null) {
            return _InprivateAccount24!!
        }
        _InprivateAccount24 = ImageVector.Builder(
            name = "InprivateAccount24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 14f)
                curveToRelative(1.21f, 0f, 2.2f, 0.95f, 2.25f, 2.15f)
                verticalLineToRelative(0.1f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-0.75f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.53f, 0.2f, 1.05f, 0.54f, 1.46f)
                curveTo(7.3f, 19.76f, 9.26f, 20.5f, 12f, 20.5f)
                verticalLineToRelative(-0.75f)
                horizontalLineToRelative(6.64f)
                curveTo(17.08f, 21.25f, 14.85f, 22f, 12f, 22f)
                curveToRelative(-3.15f, 0f, -5.53f, -0.9f, -7.1f, -2.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.9f, -2.43f)
                verticalLineToRelative(-0.58f)
                curveTo(4f, 15f, 5.01f, 14f, 6.25f, 14f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(1.72f, 4.75f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(7.98f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.51f, 1.5f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, false, true, 4f, 2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-0.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                verticalLineTo(10f)
                horizontalLineToRelative(4f)
                arcToRelative(5f, 5f, 0f, true, true, -4f, -8f)
                close()
                moveToRelative(4.98f, 5.5f)
                arcToRelative(4.97f, 4.97f, 0f, false, true, -0.4f, 1.5f)
                horizontalLineTo(12f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(4.98f)
                close()
                moveToRelative(-0.4f, -2.5f)
                curveToRelative(0.2f, 0.47f, 0.34f, 0.97f, 0.4f, 1.5f)
                horizontalLineTo(12f)
                verticalLineTo(5f)
                horizontalLineToRelative(4.58f)
                close()
            }
        }.build()
        return _InprivateAccount24!!
    }

@Suppress("ObjectPropertyName")
private var _InprivateAccount24: ImageVector? = null
