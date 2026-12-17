package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Person532: ImageVector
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
                moveTo(23f, 9f)
                arcTo(7f, 7f, 0f, true, true, 9f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(6f, 21.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(12.05f)
                lineToRelative(0.19f, -2f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 16f, 30f)
                curveToRelative(1.14f, 0f, 2.25f, -0.1f, 3.3f, -0.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.17f, -2f)
                curveToRelative(-0.98f, 0.2f, -2.03f, 0.3f, -3.13f, 0.3f)
                curveToRelative(-2.88f, 0f, -5.43f, -0.74f, -7.24f, -1.9f)
                curveTo(6.94f, 24.96f, 6f, 23.48f, 6f, 22f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(22.25f, 17f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.9f)
                lineToRelative(-0.5f, 5.26f)
                arcToRelative(1f, 1f, 0f, false, false, 1.13f, 1.08f)
                lineToRelative(3.16f, -0.43f)
                arcTo(2.6f, 2.6f, 0f, true, true, 25.4f, 29f)
                horizontalLineToRelative(-0.61f)
                curveToRelative(-0.8f, 0f, -1.59f, -0.3f, -2.18f, -0.85f)
                lineToRelative(-0.42f, -0.39f)
                arcToRelative(1f, 1f, 0f, false, false, -1.36f, 1.48f)
                lineToRelative(0.43f, 0.38f)
                arcTo(5.22f, 5.22f, 0f, false, false, 24.78f, 31f)
                horizontalLineToRelative(0.61f)
                arcToRelative(4.6f, 4.6f, 0f, true, false, -0.61f, -9.17f)
                lineToRelative(-1.92f, 0.26f)
                lineToRelative(0.3f, -3.09f)
                horizontalLineToRelative(5.34f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6.25f)
                close()
            }
        }.build()
        return _Person532!!
    }

@Suppress("ObjectPropertyName")
private var _Person532: ImageVector? = null
