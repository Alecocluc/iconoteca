package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonTag24: ImageVector
    get() {
        if (_PersonTag24 != null) {
            return _PersonTag24!!
        }
        _PersonTag24 = ImageVector.Builder(
            name = "PersonTag24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 14f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.74f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.54f, 0.2f, 1.06f, 0.54f, 1.46f)
                curveTo(5.29f, 19.75f, 7.26f, 20.5f, 10f, 20.5f)
                curveToRelative(1.1f, 0f, 2.08f, -0.12f, 2.94f, -0.37f)
                lineToRelative(1.17f, 1.2f)
                curveToRelative(-1.18f, 0.44f, -2.55f, 0.67f, -4.11f, 0.67f)
                curveToRelative(-3.15f, 0f, -5.53f, -0.9f, -7.1f, -2.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.9f, -2.44f)
                verticalLineToRelative(-0.58f)
                curveTo(2f, 15f, 3f, 14f, 4.25f, 14f)
                horizontalLineTo(11f)
                close()
                moveToRelative(4f, -7f)
                arcTo(5f, 5f, 0f, true, false, 5f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(6.5f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(10.07f, 15.4f)
                lineToRelative(-4f, -4.07f)
                arcToRelative(2f, 2f, 0f, false, true, -0.57f, -1.4f)
                verticalLineToRelative(-2.94f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2.92f)
                arcToRelative(2f, 2f, 0f, false, true, 1.4f, 0.58f)
                lineToRelative(4.08f, 4.02f)
                arcToRelative(2f, 2f, 0f, false, true, 0.02f, 2.83f)
                lineToRelative(-3f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, -2.85f, -0.02f)
                close()
                moveTo(15f, 16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _PersonTag24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTag24: ImageVector? = null
