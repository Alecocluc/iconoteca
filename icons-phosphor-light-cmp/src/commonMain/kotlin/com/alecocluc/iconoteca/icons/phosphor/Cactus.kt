package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Cactus: ImageVector
    get() {
        if (_Cactus != null) {
            return _Cactus!!
        }
        _Cactus = ImageVector.Builder(
            name = "Cactus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 210f)
                horizontalLineTo(166f)
                verticalLineTo(182f)
                horizontalLineToRelative(6f)
                arcToRelative(66.08f, 66.08f, 0f, false, false, 66f, -66f)
                arcToRelative(26f, 26f, 0f, false, false, -52f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineToRelative(-6f)
                verticalLineTo(56f)
                arcToRelative(38f, 38f, 0f, false, false, -76f, 0f)
                verticalLineTo(90f)
                horizontalLineTo(84f)
                arcTo(14f, 14f, 0f, false, true, 70f, 76f)
                arcToRelative(26f, 26f, 0f, false, false, -52f, 0f)
                arcToRelative(66.08f, 66.08f, 0f, false, false, 66f, 66f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(68f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(96f, 130f)
                horizontalLineTo(84f)
                arcTo(54.06f, 54.06f, 0f, false, true, 30f, 76f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                arcToRelative(26f, 26f, 0f, false, false, 26f, 26f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(56f)
                arcToRelative(26f, 26f, 0f, false, true, 52f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(12f)
                arcToRelative(26f, 26f, 0f, false, false, 26f, -26f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                arcToRelative(54.06f, 54.06f, 0f, false, true, -54f, 54f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(34f)
                horizontalLineTo(102f)
                verticalLineTo(136f)
                arcTo(6f, 6f, 0f, false, false, 96f, 130f)
                close()
            }
        }.build()
        return _Cactus!!
    }

@Suppress("ObjectPropertyName")
private var _Cactus: ImageVector? = null
