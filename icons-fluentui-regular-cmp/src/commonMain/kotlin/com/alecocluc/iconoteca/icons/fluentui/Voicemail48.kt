package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Voicemail48: ImageVector
    get() {
        if (_Voicemail48 != null) {
            return _Voicemail48!!
        }
        _Voicemail48 = ImageVector.Builder(
            name = "Voicemail48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 24f)
                curveToRelative(0f, -1.3f, -0.42f, -2.51f, -1.13f, -3.5f)
                horizontalLineToRelative(6.26f)
                arcTo(6f, 6f, 0f, true, false, 32f, 18f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, true, false, 6f, 6f)
                close()
                moveToRelative(-2.5f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveTo(8.25f, 8f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(4f, 38.1f, 5.9f, 40f, 8.25f, 40f)
                horizontalLineToRelative(31.5f)
                curveTo(42.1f, 40f, 44f, 38.1f, 44f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(44f, 9.9f, 42.1f, 8f, 39.75f, 8f)
                horizontalLineTo(8.25f)
                close()
                moveTo(6.5f, 12.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(31.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(23.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(8.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-23.5f)
                close()
            }
        }.build()
        return _Voicemail48!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail48: ImageVector? = null
