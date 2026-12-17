package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Question20: ImageVector
    get() {
        if (_Question20 != null) {
            return _Question20!!
        }
        _Question20 = ImageVector.Builder(
            name = "Question20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                curveToRelative(0f, 1.25f, -0.7f, 1.86f, -1.58f, 2.62f)
                lineToRelative(-0.03f, 0.03f)
                curveToRelative(-0.86f, 0.73f, -1.89f, 1.62f, -1.89f, 3.35f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(13f)
                curveToRelative(0f, -1.25f, 0.7f, -1.86f, 1.58f, -2.62f)
                lineToRelative(0.03f, -0.03f)
                curveTo(12.97f, 9.62f, 14f, 8.73f, 14f, 7f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveToRelative(0f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _Question20!!
    }

@Suppress("ObjectPropertyName")
private var _Question20: ImageVector? = null
