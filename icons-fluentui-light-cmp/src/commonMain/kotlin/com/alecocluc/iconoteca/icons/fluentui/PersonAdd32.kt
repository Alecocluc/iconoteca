package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PersonAdd32: ImageVector
    get() {
        if (_PersonAdd32 != null) {
            return _PersonAdd32!!
        }
        _PersonAdd32 = ImageVector.Builder(
            name = "PersonAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 9f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcTo(7f, 7f, 0f, false, true, 9f, 9f)
                close()
                moveToRelative(7f, -6f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0.38f, 15f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.67f)
                curveTo(4f, 24.32f, 6.77f, 30f, 16f, 30f)
                curveToRelative(0.43f, 0f, 0.84f, -0.01f, 1.24f, -0.04f)
                curveToRelative(-0.31f, -0.3f, -0.6f, -0.62f, -0.87f, -0.96f)
                horizontalLineTo(16f)
                curveToRelative(-8.77f, 0f, -11f, -5.32f, -11f, -6.83f)
                verticalLineToRelative(-0.67f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 19f)
                horizontalLineToRelative(8.2f)
                curveToRelative(0.2f, -0.35f, 0.43f, -0.68f, 0.68f, -1f)
                close()
                moveToRelative(7.12f, 13f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
                moveToRelative(1f, -12.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3.75f)
                horizontalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(23f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(24f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(24.5f)
                verticalLineToRelative(-3.75f)
                close()
            }
        }.build()
        return _PersonAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAdd32: ImageVector? = null
