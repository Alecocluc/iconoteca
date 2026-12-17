package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagLockAccent24: ImageVector
    get() {
        if (_TagLockAccent24 != null) {
            return _TagLockAccent24!!
        }
        _TagLockAccent24 = ImageVector.Builder(
            name = "TagLockAccent24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.75f, 2.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 1.75f, 1.75f)
                verticalLineToRelative(5.46f)
                arcToRelative(2.73f, 2.73f, 0f, false, true, -0.8f, 1.95f)
                lineToRelative(-0.33f, 0.33f)
                arcTo(3.5f, 3.5f, 0f, false, false, 14f, 14f)
                verticalLineToRelative(0.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, 2.45f)
                verticalLineToRelative(3.84f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.69f, -0.18f)
                lineTo(3.84f, 15.7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -3.88f)
                lineToRelative(8.5f, -8.51f)
                arcToRelative(2.73f, 2.73f, 0f, false, true, 1.95f, -0.81f)
                horizontalLineToRelative(5.46f)
                close()
            }
        }.build()
        return _TagLockAccent24!!
    }

@Suppress("ObjectPropertyName")
private var _TagLockAccent24: ImageVector? = null
