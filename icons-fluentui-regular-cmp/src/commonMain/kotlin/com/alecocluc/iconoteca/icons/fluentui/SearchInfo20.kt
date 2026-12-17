package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SearchInfo20: ImageVector
    get() {
        if (_SearchInfo20 != null) {
            return _SearchInfo20!!
        }
        _SearchInfo20 = ImageVector.Builder(
            name = "SearchInfo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.73f, 14.44f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(3.42f, 3.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.77f)
                lineToRelative(-0.07f, -0.06f)
                lineToRelative(-3.42f, -3.41f)
                close()
                moveToRelative(-0.71f, -0.71f)
                arcTo(5.54f, 5.54f, 0f, false, false, 15f, 9.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -1.98f, 4.23f)
                close()
                moveTo(9.5f, 8.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _SearchInfo20!!
    }

@Suppress("ObjectPropertyName")
private var _SearchInfo20: ImageVector? = null
