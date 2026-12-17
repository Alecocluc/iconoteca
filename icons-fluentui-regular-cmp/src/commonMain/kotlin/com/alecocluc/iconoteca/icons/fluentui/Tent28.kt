package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tent28: ImageVector
    get() {
        if (_Tent28 != null) {
            return _Tent28!!
        }
        _Tent28 = ImageVector.Builder(
            name = "Tent28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.6f, 3.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.15f, 0f)
                curveToRelative(-1.8f, 2.15f, -5.34f, 4.71f, -7.37f, 5.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.38f, 0.55f)
                lineTo(4.06f, 21.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.26f)
                lineTo(22.35f, 9.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.38f, -0.55f)
                curveToRelative(-2.03f, -1.14f, -5.57f, -3.7f, -7.37f, -5.85f)
                close()
                moveToRelative(4.94f, 18.27f)
                curveToRelative(-2.04f, -2.87f, -3.48f, -5.67f, -4.82f, -10.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.45f, 0.01f)
                curveToRelative(-1.47f, 5.75f, -3.22f, 8.62f, -4.83f, 10.8f)
                horizontalLineTo(5.58f)
                lineToRelative(1.55f, -11.3f)
                arcToRelative(34.72f, 34.72f, 0f, false, false, 6.9f, -5.37f)
                arcToRelative(34.73f, 34.73f, 0f, false, false, 6.89f, 5.36f)
                lineToRelative(1.55f, 11.3f)
                horizontalLineToRelative(-2.93f)
                close()
                moveToRelative(-1.82f, 0f)
                horizontalLineToRelative(-7.44f)
                arcTo(28.32f, 28.32f, 0f, false, false, 14f, 13.61f)
                arcToRelative(29.28f, 29.28f, 0f, false, false, 3.72f, 7.87f)
                close()
            }
        }.build()
        return _Tent28!!
    }

@Suppress("ObjectPropertyName")
private var _Tent28: ImageVector? = null
