package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoAdd20: ImageVector
    get() {
        if (_VideoAdd20 != null) {
            return _VideoAdd20!!
        }
        _VideoAdd20 = ImageVector.Builder(
            name = "VideoAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(4.26f)
                curveToRelative(0.3f, -0.26f, 0.64f, -0.48f, 1f, -0.66f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -1.05f, 1.76f)
                arcToRelative(5.56f, 5.56f, 0f, false, true, 0.04f, 1.07f)
                arcTo(3f, 3f, 0f, false, false, 13f, 12f)
                verticalLineToRelative(-0.32f)
                lineToRelative(3.04f, 2.1f)
                curveToRelative(0.83f, 0.57f, 1.96f, -0.03f, 1.96f, -1.03f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1f, -1.13f, -1.6f, -1.96f, -1.03f)
                lineTo(13f, 6.32f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(8f, 4.54f)
                lineToRelative(3.6f, -2.5f)
                curveToRelative(0.17f, -0.1f, 0.4f, 0.01f, 0.4f, 0.21f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(13f, 10.46f)
                verticalLineTo(7.54f)
                close()
                moveToRelative(-3f, 6.96f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _VideoAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoAdd20: ImageVector? = null
