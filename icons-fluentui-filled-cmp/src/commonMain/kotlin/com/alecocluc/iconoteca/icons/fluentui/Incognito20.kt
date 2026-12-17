package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Incognito20: ImageVector
    get() {
        if (_Incognito20 != null) {
            return _Incognito20!!
        }
        _Incognito20 = ImageVector.Builder(
            name = "Incognito20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.08f, 8.75f)
                arcToRelative(34.9f, 34.9f, 0f, false, true, 11.86f, 0f)
                lineToRelative(1.48f, 0.24f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.16f, -0.98f)
                lineToRelative(-1.13f, -0.19f)
                arcToRelative(1.42f, 1.42f, 0f, false, false, -0.08f, -0.22f)
                lineToRelative(-1.65f, -3.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.37f, -0.9f)
                horizontalLineToRelative(-6.7f)
                curveToRelative(-0.6f, 0f, -1.13f, 0.35f, -1.37f, 0.9f)
                lineTo(3.63f, 7.6f)
                lineToRelative(-0.09f, 0.23f)
                lineTo(2.42f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.16f, 0.98f)
                arcToRelative(90.9f, 90.9f, 0f, false, true, 1.5f, -0.24f)
                close()
                moveTo(3f, 13.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(5.5f, 10f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 3.46f, 4f)
                horizontalLineToRelative(2.08f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(8.96f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.46f, -3f)
                close()
                moveToRelative(6.5f, 3.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
            }
        }.build()
        return _Incognito20!!
    }

@Suppress("ObjectPropertyName")
private var _Incognito20: ImageVector? = null
