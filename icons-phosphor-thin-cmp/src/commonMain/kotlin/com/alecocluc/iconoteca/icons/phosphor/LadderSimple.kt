package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LadderSimple: ImageVector
    get() {
        if (_LadderSimple != null) {
            return _LadderSimple!!
        }
        _LadderSimple = ImageVector.Builder(
            name = "LadderSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 28f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(68f)
                horizontalLineTo(68f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(188f)
                horizontalLineTo(188f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(32f)
                arcTo(4f, 4f, 0f, false, false, 192f, 28f)
                close()
                moveToRelative(-4f, 48f)
                verticalLineToRelative(48f)
                horizontalLineTo(68f)
                verticalLineTo(76f)
                close()
                moveTo(68f, 180f)
                verticalLineTo(132f)
                horizontalLineTo(188f)
                verticalLineToRelative(48f)
                close()
            }
        }.build()
        return _LadderSimple!!
    }

@Suppress("ObjectPropertyName")
private var _LadderSimple: ImageVector? = null
