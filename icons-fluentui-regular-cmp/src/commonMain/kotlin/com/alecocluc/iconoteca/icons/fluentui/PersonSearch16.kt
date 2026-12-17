package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonSearch16: ImageVector
    get() {
        if (_PersonSearch16 != null) {
            return _PersonSearch16!!
        }
        _PersonSearch16 = ImageVector.Builder(
            name = "PersonSearch16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.74f, -1.45f, 3.53f, -3.96f, 3.92f)
                lineTo(9.12f, 13f)
                curveToRelative(2.5f, -0.05f, 3.88f, -1.58f, 3.88f, -3f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(8.74f)
                curveToRelative(-0.12f, -0.36f, -0.3f, -0.7f, -0.5f, -1f)
                horizontalLineToRelative(4.26f)
                close()
                moveTo(9f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 9f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(0f, 1f)
                arcTo(1.75f, 1.75f, 0f, true, false, 9f, 6f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
                moveTo(4.5f, 14f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(7.3f, 12.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 4.5f, 14f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _PersonSearch16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSearch16: ImageVector? = null
