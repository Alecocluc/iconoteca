package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Emoji48: ImageVector
    get() {
        if (_Emoji48 != null) {
            return _Emoji48!!
        }
        _Emoji48 = ImageVector.Builder(
            name = "Emoji48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 22f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveTo(33f, 19.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveTo(18.45f, 34.68f)
                curveToRelative(1.71f, 0.9f, 3.62f, 1.34f, 5.55f, 1.32f)
                arcToRelative(11.72f, 11.72f, 0f, false, false, 9.82f, -5.1f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.13f, -1.3f)
                arcTo(9.21f, 9.21f, 0f, false, true, 24f, 33.5f)
                arcToRelative(9.22f, 9.22f, 0f, false, true, -7.69f, -3.9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.13f, 1.3f)
                curveToRelative(1.1f, 1.6f, 2.56f, 2.9f, 4.27f, 3.78f)
                close()
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, -35f, 0f)
                close()
            }
        }.build()
        return _Emoji48!!
    }

@Suppress("ObjectPropertyName")
private var _Emoji48: ImageVector? = null
