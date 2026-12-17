package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSync32: ImageVector
    get() {
        if (_DocumentSync32 != null) {
            return _DocumentSync32!!
        }
        _DocumentSync32 = ImageVector.Builder(
            name = "DocumentSync32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(15f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-8.84f)
                arcTo(9f, 9f, 0f, false, false, 5f, 15.2f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(2f, 0.12f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6.88f)
                arcToRelative(3f, 3f, 0f, false, false, -0.76f, -1.3f)
                lineTo(20.3f, 2.89f)
                arcTo(3f, 3f, 0f, false, false, 19f, 2.12f)
                close()
                moveTo(17f, 23f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 15f, 0f)
                close()
                moveToRelative(-2.75f, 0f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.85f)
                arcToRelative(3f, 3f, 0f, false, false, -4.4f, -0.9f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.8f, 0.1f)
                curveToRelative(-0.48f, -0.24f, -0.63f, -0.88f, -0.2f, -1.23f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 6.8f, 1.47f)
                verticalLineToRelative(-1.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveToRelative(-2.17f, 2.58f)
                curveToRelative(0.33f, 0.33f, 0.33f, 0.88f, -0.06f, 1.15f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, -6.52f, -1.67f)
                verticalLineToRelative(1.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.9f)
                arcToRelative(3f, 3f, 0f, false, false, 4.22f, 1.02f)
                curveToRelative(0.3f, -0.19f, 0.7f, -0.2f, 0.96f, 0.06f)
                close()
            }
        }.build()
        return _DocumentSync32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSync32: ImageVector? = null
