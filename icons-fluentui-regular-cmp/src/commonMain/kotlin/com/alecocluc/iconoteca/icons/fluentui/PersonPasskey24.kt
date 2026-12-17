package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonPasskey24: ImageVector
    get() {
        if (_PersonPasskey24 != null) {
            return _PersonPasskey24!!
        }
        _PersonPasskey24 = ImageVector.Builder(
            name = "PersonPasskey24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 16.66f)
                arcToRelative(3.51f, 3.51f, 0f, false, true, -2f, -3.16f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 4.5f, 3.36f)
                verticalLineTo(17f)
                lineToRelative(1.15f, 1.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(20.5f, 20f)
                lineToRelative(1.16f, 1.16f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0.02f, 0.7f)
                lineToRelative(-1.83f, 1.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.72f, 0.01f)
                lineToRelative(-0.98f, -0.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, -0.36f)
                verticalLineToRelative(-5.85f)
                close()
                moveTo(20.5f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveTo(12f, 22f)
                curveToRelative(1.97f, 0f, 3.64f, -0.35f, 5f, -1.07f)
                verticalLineToRelative(-1.76f)
                curveToRelative(-1.22f, 0.88f, -2.88f, 1.33f, -5f, 1.33f)
                curveToRelative(-2.74f, 0f, -4.7f, -0.74f, -5.96f, -2.21f)
                curveToRelative(-0.34f, -0.41f, -0.54f, -0.93f, -0.54f, -1.46f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(9.22f)
                arcToRelative(4.47f, 4.47f, 0f, false, true, -0.44f, -1.5f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 14f, 4f, 15f, 4f, 16.25f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.89f, 0.32f, 1.75f, 0.9f, 2.43f)
                curveTo(6.47f, 21.1f, 8.85f, 22f, 12f, 22f)
                close()
                moveToRelative(0f, -20f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _PersonPasskey24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPasskey24: ImageVector? = null
