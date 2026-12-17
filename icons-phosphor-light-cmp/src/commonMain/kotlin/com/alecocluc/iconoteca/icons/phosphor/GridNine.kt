package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GridNine: ImageVector
    get() {
        if (_GridNine != null) {
            return _GridNine!!
        }
        _GridNine = ImageVector.Builder(
            name = "GridNine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 50f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 64f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 216f, 50f)
                close()
                moveTo(102f, 146f)
                verticalLineTo(110f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(36f)
                close()
                moveToRelative(52f, 12f)
                verticalLineToRelative(36f)
                horizontalLineTo(102f)
                verticalLineTo(158f)
                close()
                moveTo(38f, 110f)
                horizontalLineTo(90f)
                verticalLineToRelative(36f)
                horizontalLineTo(38f)
                close()
                moveToRelative(64f, -12f)
                verticalLineTo(62f)
                horizontalLineToRelative(52f)
                verticalLineTo(98f)
                close()
                moveToRelative(64f, 12f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(36f)
                horizontalLineTo(166f)
                close()
                moveToRelative(52f, -46f)
                verticalLineTo(98f)
                horizontalLineTo(166f)
                verticalLineTo(62f)
                horizontalLineToRelative(50f)
                arcTo(2f, 2f, 0f, false, true, 218f, 64f)
                close()
                moveTo(40f, 62f)
                horizontalLineTo(90f)
                verticalLineTo(98f)
                horizontalLineTo(38f)
                verticalLineTo(64f)
                arcTo(2f, 2f, 0f, false, true, 40f, 62f)
                close()
                moveTo(38f, 192f)
                verticalLineTo(158f)
                horizontalLineTo(90f)
                verticalLineToRelative(36f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 192f)
                close()
                moveToRelative(178f, 2f)
                horizontalLineTo(166f)
                verticalLineTo(158f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(34f)
                arcTo(2f, 2f, 0f, false, true, 216f, 194f)
                close()
            }
        }.build()
        return _GridNine!!
    }

@Suppress("ObjectPropertyName")
private var _GridNine: ImageVector? = null
