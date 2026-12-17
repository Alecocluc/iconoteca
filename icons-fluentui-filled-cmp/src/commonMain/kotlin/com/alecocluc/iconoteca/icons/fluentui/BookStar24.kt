package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookStar24: ImageVector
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
                moveTo(11.6f, 9.53f)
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
                moveTo(4f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineTo(18f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(14.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 19.5f)
                verticalLineToRelative(-15f)
                close()
                moveToRelative(6.54f, 4.1f)
                lineToRelative(-2.46f, 0.37f)
                arcToRelative(0.68f, 0.68f, 0f, false, false, -0.37f, 1.15f)
                lineToRelative(1.78f, 1.74f)
                lineToRelative(-0.42f, 2.45f)
                curveToRelative(-0.1f, 0.55f, 0.48f, 0.97f, 0.98f, 0.71f)
                lineToRelative(2.2f, -1.15f)
                lineToRelative(2.2f, 1.15f)
                arcToRelative(0.68f, 0.68f, 0f, false, false, 0.98f, -0.71f)
                lineToRelative(-0.42f, -2.45f)
                lineToRelative(1.78f, -1.74f)
                arcToRelative(0.68f, 0.68f, 0f, false, false, -0.37f, -1.15f)
                lineToRelative(-2.46f, -0.36f)
                lineToRelative(-1.1f, -2.23f)
                arcToRelative(0.68f, 0.68f, 0f, false, false, -1.22f, 0f)
                lineToRelative(-1.1f, 2.23f)
                close()
            }
        }.build()
        return _BookStar24!!
    }

@Suppress("ObjectPropertyName")
private var _BookStar24: ImageVector? = null
