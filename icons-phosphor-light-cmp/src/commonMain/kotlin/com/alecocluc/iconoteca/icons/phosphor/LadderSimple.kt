package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LadderSimple: ImageVector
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
                moveTo(192f, 26f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(66f)
                horizontalLineTo(70f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(190f)
                horizontalLineTo(186f)
                verticalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(32f)
                arcTo(6f, 6f, 0f, false, false, 192f, 26f)
                close()
                moveToRelative(-6f, 52f)
                verticalLineToRelative(44f)
                horizontalLineTo(70f)
                verticalLineTo(78f)
                close()
                moveTo(70f, 178f)
                verticalLineTo(134f)
                horizontalLineTo(186f)
                verticalLineToRelative(44f)
                close()
            }
        }.build()
        return _LadderSimple!!
    }

@Suppress("ObjectPropertyName")
private var _LadderSimple: ImageVector? = null
