package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyMultiple16: ImageVector
    get() {
        if (_KeyMultiple16 != null) {
            return _KeyMultiple16!!
        }
        _KeyMultiple16 = ImageVector.Builder(
            name = "KeyMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.96f, 1.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.89f, 4.19f)
                lineTo(1.15f, 8.15f)
                arcTo(0.5f, 0.5f, 0f, false, false, 1f, 8.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 10f)
                verticalLineTo(8.7f)
                lineToRelative(0.88f, -0.87f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, 1.08f, -6.8f)
                close()
                moveTo(7f, 5f)
                arcToRelative(4f, 4f, 0f, true, true, 6f, 3.46f)
                verticalLineToRelative(1.83f)
                lineToRelative(0.85f, 0.86f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-0.64f, 0.65f)
                lineToRelative(0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, 0.75f)
                lineToRelative(-2f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, 0f)
                lineToRelative(-2f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.2f, -0.4f)
                verticalLineTo(8.46f)
                arcTo(4f, 4f, 0f, false, true, 7f, 5f)
                close()
                moveToRelative(4.75f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _KeyMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _KeyMultiple16: ImageVector? = null
