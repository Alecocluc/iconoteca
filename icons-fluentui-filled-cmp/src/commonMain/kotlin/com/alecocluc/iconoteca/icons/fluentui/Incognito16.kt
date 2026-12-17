package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Incognito16: ImageVector
    get() {
        if (_Incognito16 != null) {
            return _Incognito16!!
        }
        _Incognito16 = ImageVector.Builder(
            name = "Incognito16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                arcToRelative(3f, 3f, 0f, true, true, -2.96f, 3.5f)
                horizontalLineTo(6.96f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(2.08f)
                arcTo(3f, 3f, 0f, false, true, 12f, 8f)
                close()
                moveTo(4f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-1.12f, -7f)
                curveToRelative(0.57f, 0f, 1.09f, 0.32f, 1.34f, 0.83f)
                lineToRelative(1.53f, 3.06f)
                lineToRelative(0.3f, 0.04f)
                lineToRelative(0.4f, 0.05f)
                lineToRelative(0.13f, 0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.16f, 0.98f)
                lineToRelative(-0.13f, -0.02f)
                arcToRelative(26.36f, 26.36f, 0f, false, false, -1.77f, -0.22f)
                arcTo(43.8f, 43.8f, 0f, false, false, 8f, 6.5f)
                arcToRelative(43.8f, 43.8f, 0f, false, false, -6.29f, 0.47f)
                lineTo(1.58f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.16f, -0.98f)
                lineToRelative(0.14f, -0.03f)
                lineToRelative(0.39f, -0.05f)
                lineToRelative(0.3f, -0.04f)
                lineToRelative(1.53f, -3.06f)
                curveToRelative(0.25f, -0.5f, 0.77f, -0.83f, 1.34f, -0.83f)
                horizontalLineToRelative(5.76f)
                close()
            }
        }.build()
        return _Incognito16!!
    }

@Suppress("ObjectPropertyName")
private var _Incognito16: ImageVector? = null
