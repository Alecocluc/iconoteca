package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagMultiple20: ImageVector
    get() {
        if (_TagMultiple20 != null) {
            return _TagMultiple20!!
        }
        _TagMultiple20 = ImageVector.Builder(
            name = "TagMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 6.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(9.2f, 2.59f)
                arcTo(2f, 2f, 0f, false, true, 10.63f, 2f)
                horizontalLineToRelative(4.45f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4.37f)
                arcToRelative(2f, 2f, 0f, false, true, -0.59f, 1.43f)
                lineToRelative(-5.82f, 5.76f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, -0.01f)
                lineToRelative(-4.38f, -4.39f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.82f)
                lineTo(9.2f, 2.59f)
                close()
                moveToRelative(1.42f, 0.41f)
                arcToRelative(1f, 1f, 0f, false, false, -0.7f, 0.3f)
                lineTo(4.15f, 9.03f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                lineToRelative(4.39f, 4.38f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(5.83f, -5.76f)
                arcToRelative(1f, 1f, 0f, false, false, 0.3f, -0.7f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-4.46f)
                close()
                moveTo(3f, 11.8f)
                arcToRelative(2f, 2f, 0f, false, false, 0.46f, 2.11f)
                lineToRelative(2.97f, 2.98f)
                arcToRelative(4f, 4f, 0f, false, false, 5.65f, 0.02f)
                lineToRelative(4.4f, -4.36f)
                arcToRelative(2f, 2f, 0f, false, false, 0.6f, -1.43f)
                verticalLineToRelative(-0.57f)
                lineToRelative(-5f, 4.96f)
                lineToRelative(-0.15f, 0.13f)
                lineToRelative(-0.56f, 0.55f)
                arcToRelative(3f, 3f, 0f, false, true, -4.23f, 0f)
                lineToRelative(-0.5f, -0.5f)
                arcToRelative(4.05f, 4.05f, 0f, false, true, -0.2f, -0.2f)
                lineToRelative(-2.98f, -2.98f)
                arcTo(2f, 2f, 0f, false, true, 3f, 11.8f)
                close()
            }
        }.build()
        return _TagMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _TagMultiple20: ImageVector? = null
