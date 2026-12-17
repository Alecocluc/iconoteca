package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Voicemail32: ImageVector
    get() {
        if (_Voicemail32 != null) {
            return _Voicemail32!!
        }
        _Voicemail32 = ImageVector.Builder(
            name = "Voicemail32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 16f)
                arcToRelative(4f, 4f, 0f, true, true, -4f, -4f)
                horizontalLineToRelative(10f)
                arcToRelative(4f, 4f, 0f, true, true, -3.46f, 2f)
                horizontalLineToRelative(-3.08f)
                curveToRelative(0.35f, 0.59f, 0.54f, 1.27f, 0.54f, 2f)
                close()
                moveToRelative(-4f, 2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(8f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(17.5f)
                curveTo(2f, 26.55f, 3.46f, 28f, 5.25f, 28f)
                horizontalLineToRelative(21.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(7.25f)
                curveTo(30f, 5.45f, 28.54f, 4f, 26.75f, 4f)
                horizontalLineTo(5.25f)
                close()
                moveTo(4f, 7.25f)
                curveTo(4f, 6.56f, 4.56f, 6f, 5.25f, 6f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(17.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 26f, 4f, 25.44f, 4f, 24.75f)
                verticalLineTo(7.25f)
                close()
            }
        }.build()
        return _Voicemail32!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail32: ImageVector? = null
