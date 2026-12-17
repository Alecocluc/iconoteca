package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Location28: ImageVector
    get() {
        if (_Location28 != null) {
            return _Location28!!
        }
        _Location28 = ImageVector.Builder(
            name = "Location28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.58f, 5.08f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 14.84f, 14.84f)
                verticalLineToRelative(0.01f)
                lineToRelative(-5.51f, 5.3f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.82f, 0f)
                lineToRelative(-5.5f, -5.3f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 0f, -14.85f)
                close()
                moveToRelative(13.78f, 1.06f)
                arcTo(9f, 9f, 0f, false, false, 7.64f, 18.86f)
                lineToRelative(5.5f, 5.29f)
                curveToRelative(0.48f, 0.46f, 1.24f, 0.46f, 1.73f, 0f)
                lineToRelative(5.5f, -5.3f)
                arcToRelative(9f, 9f, 0f, false, false, 0f, -12.71f)
                close()
                moveTo(14f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _Location28!!
    }

@Suppress("ObjectPropertyName")
private var _Location28: ImageVector? = null
