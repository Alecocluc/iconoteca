package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentOnePageMultiple32: ImageVector
    get() {
        if (_DocumentOnePageMultiple32 != null) {
            return _DocumentOnePageMultiple32!!
        }
        _DocumentOnePageMultiple32 = ImageVector.Builder(
            name = "DocumentOnePageMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 5.75f)
                curveToRelative(1.17f, 0.49f, 2f, 1.65f, 2f, 3f)
                verticalLineToRelative(14.5f)
                arcTo(6.75f, 6.75f, 0f, false, true, 21.25f, 30f)
                horizontalLineToRelative(-10.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3f, -2f)
                horizontalLineToRelative(13.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 26f, 23.25f)
                verticalLineTo(5.75f)
                close()
                moveTo(21.25f, 2f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-14f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 23.25f)
                verticalLineToRelative(-18f)
                curveTo(4f, 3.45f, 5.46f, 2f, 7.25f, 2f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(-14f, 2f)
                curveTo(6.56f, 4f, 6f, 4.56f, 6f, 5.25f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(14f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-18f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-14f)
                close()
                moveTo(19f, 19f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineTo(19f)
                close()
                moveToRelative(0f, -6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineTo(19f)
                close()
                moveToRelative(0f, -6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineTo(19f)
                close()
            }
        }.build()
        return _DocumentOnePageMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentOnePageMultiple32: ImageVector? = null
