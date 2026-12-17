package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LineHorizontal4Search16: ImageVector
    get() {
        if (_LineHorizontal4Search16 != null) {
            return _LineHorizontal4Search16!!
        }
        _LineHorizontal4Search16 = ImageVector.Builder(
            name = "LineHorizontal4Search16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 8f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(13.3f, 6.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 10.5f, 8f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(3.43f, 3.06f)
                lineTo(12.88f, 9f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.3f, 0f, 0.57f, -0.18f, 0.68f, -0.44f)
                close()
                moveTo(7.15f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.9f, -1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.4f)
                close()
                moveTo(6.25f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6f, 4.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-3.5f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
            }
        }.build()
        return _LineHorizontal4Search16!!
    }

@Suppress("ObjectPropertyName")
private var _LineHorizontal4Search16: ImageVector? = null
