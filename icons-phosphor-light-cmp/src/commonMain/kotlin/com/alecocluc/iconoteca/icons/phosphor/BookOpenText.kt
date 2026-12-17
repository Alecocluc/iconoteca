package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BookOpenText: ImageVector
    get() {
        if (_BookOpenText != null) {
            return _BookOpenText!!
        }
        _BookOpenText = ImageVector.Builder(
            name = "BookOpenText",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 50f)
                horizontalLineTo(160f)
                arcToRelative(38f, 38f, 0f, false, false, -32f, 17.55f)
                arcTo(38f, 38f, 0f, false, false, 96f, 50f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 64f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(96f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, 26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, -26f)
                horizontalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 224f, 50f)
                close()
                moveTo(96f, 194f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(96f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, 26f)
                verticalLineTo(204.31f)
                arcTo(37.86f, 37.86f, 0f, false, false, 96f, 194f)
                close()
                moveToRelative(130f, -2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(160f)
                arcToRelative(37.87f, 37.87f, 0f, false, false, -26f, 10.32f)
                verticalLineTo(88f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, -26f)
                horizontalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(206f, 96f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 206f, 96f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 206f, 128f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 206f, 160f)
                close()
            }
        }.build()
        return _BookOpenText!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenText: ImageVector? = null
