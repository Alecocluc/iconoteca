package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Person532: ImageVector
    get() {
        if (_Person532 != null) {
            return _Person532!!
        }
        _Person532 = ImageVector.Builder(
            name = "Person532",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 16f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(-8.5f, 2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 16f, 30f)
                curveToRelative(1.14f, 0f, 2.25f, -0.1f, 3.3f, -0.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.7f, -3.65f)
                verticalLineToRelative(-0.42f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.74f, -2.62f)
                lineToRelative(0.48f, -5.01f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(13.75f, -0.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -0.9f)
                horizontalLineToRelative(6.25f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5.34f)
                lineToRelative(-0.3f, 3.09f)
                lineToRelative(1.92f, -0.26f)
                arcToRelative(4.6f, 4.6f, 0f, true, true, 0.61f, 9.17f)
                horizontalLineToRelative(-0.61f)
                curveToRelative(-1.31f, 0f, -2.57f, -0.5f, -3.53f, -1.38f)
                lineToRelative(-0.43f, -0.38f)
                arcToRelative(1f, 1f, 0f, false, true, 1.36f, -1.48f)
                lineToRelative(0.42f, 0.4f)
                curveToRelative(0.6f, 0.54f, 1.37f, 0.84f, 2.18f, 0.84f)
                horizontalLineToRelative(0.61f)
                arcToRelative(2.6f, 2.6f, 0f, true, false, -0.35f, -5.19f)
                lineToRelative(-3.16f, 0.43f)
                arcToRelative(1f, 1f, 0f, false, true, -1.13f, -1.08f)
                lineToRelative(0.5f, -5.25f)
                close()
            }
        }.build()
        return _Person532!!
    }

@Suppress("ObjectPropertyName")
private var _Person532: ImageVector? = null
