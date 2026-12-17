package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Incognito20: ImageVector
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
                moveTo(6.17f, 4.28f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.62f, 4f)
                horizontalLineToRelative(6.76f)
                curveToRelative(0.2f, 0f, 0.36f, 0.1f, 0.45f, 0.28f)
                lineToRelative(1.22f, 2.44f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.9f, -0.44f)
                lineToRelative(-1.23f, -2.45f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.38f, 3f)
                horizontalLineTo(6.62f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0.83f)
                lineTo(4.05f, 6.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.44f)
                lineToRelative(1.22f, -2.44f)
                close()
                moveToRelative(11.25f, 4.71f)
                curveTo(11.47f, 8f, 8.52f, 8f, 2.58f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.16f, -0.98f)
                curveTo(8.47f, 7f, 11.52f, 7f, 17.58f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.16f, 0.98f)
                close()
                moveTo(5.5f, 11f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(2f, 13.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 6.96f, -0.5f)
                horizontalLineToRelative(2.08f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(8.96f)
                arcTo(3.5f, 3.5f, 0f, false, true, 2f, 13.5f)
                close()
                moveTo(14.5f, 11f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _Incognito20!!
    }

@Suppress("ObjectPropertyName")
private var _Incognito20: ImageVector? = null
