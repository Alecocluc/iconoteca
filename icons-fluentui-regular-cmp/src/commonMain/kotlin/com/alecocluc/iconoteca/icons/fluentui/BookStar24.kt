package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookStar24: ImageVector
    get() {
        if (_BookStar24 != null) {
            return _BookStar24!!
        }
        _BookStar24 = ImageVector.Builder(
            name = "BookStar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.54f, 8.6f)
                lineToRelative(1.1f, -2.22f)
                curveToRelative(0.25f, -0.5f, 0.97f, -0.5f, 1.22f, 0f)
                lineToRelative(1.1f, 2.23f)
                lineToRelative(2.46f, 0.36f)
                curveToRelative(0.56f, 0.08f, 0.78f, 0.76f, 0.37f, 1.15f)
                lineToRelative(-1.78f, 1.74f)
                lineToRelative(0.42f, 2.45f)
                curveToRelative(0.1f, 0.55f, -0.48f, 0.97f, -0.98f, 0.71f)
                lineToRelative(-2.2f, -1.15f)
                lineToRelative(-2.2f, 1.15f)
                arcToRelative(0.68f, 0.68f, 0f, false, true, -0.98f, -0.71f)
                lineToRelative(0.42f, -2.45f)
                lineToRelative(-1.78f, -1.74f)
                arcToRelative(0.68f, 0.68f, 0f, false, true, 0.37f, -1.15f)
                lineToRelative(2.46f, -0.36f)
                close()
                moveToRelative(1.06f, 0.93f)
                curveToRelative(-0.1f, 0.2f, -0.29f, 0.34f, -0.51f, 0.37f)
                lineToRelative(-1.45f, 0.21f)
                lineToRelative(1.05f, 1.02f)
                curveToRelative(0.16f, 0.16f, 0.23f, 0.39f, 0.2f, 0.6f)
                lineToRelative(-0.26f, 1.45f)
                lineToRelative(1.3f, -0.68f)
                curveToRelative(0.2f, -0.1f, 0.44f, -0.1f, 0.64f, 0f)
                lineToRelative(1.3f, 0.68f)
                lineToRelative(-0.25f, -1.44f)
                arcToRelative(0.68f, 0.68f, 0f, false, true, 0.2f, -0.6f)
                lineToRelative(1.04f, -1.03f)
                lineToRelative(-1.45f, -0.21f)
                arcToRelative(0.68f, 0.68f, 0f, false, true, -0.51f, -0.37f)
                lineToRelative(-0.65f, -1.32f)
                lineToRelative(-0.65f, 1.32f)
                close()
                moveTo(6.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineToRelative(15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 22f)
                horizontalLineToRelative(13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(14.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18f, 2f)
                horizontalLineTo(6.5f)
                close()
                moveTo(19f, 18f)
                horizontalLineTo(5.5f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _BookStar24!!
    }

@Suppress("ObjectPropertyName")
private var _BookStar24: ImageVector? = null
