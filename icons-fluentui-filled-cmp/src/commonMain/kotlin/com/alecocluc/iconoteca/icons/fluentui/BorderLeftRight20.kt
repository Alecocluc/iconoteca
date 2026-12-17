package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderLeftRight20: ImageVector
    get() {
        if (_BorderLeftRight20 != null) {
            return _BorderLeftRight20!!
        }
        _BorderLeftRight20 = ImageVector.Builder(
            name = "BorderLeftRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.04f, -1.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.58f, -1.38f)
                arcTo(3f, 3f, 0f, false, true, 17f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -1.96f, 2.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.58f, -1.39f)
                lineToRelative(0.07f, -0.03f)
                curveToRelative(0.57f, -0.21f, 0.97f, -0.76f, 0.97f, -1.4f)
                verticalLineTo(6f)
                close()
                moveTo(8.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(0f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(5.45f, 4.6f)
                arcTo(1.5f, 1.5f, 0f, false, false, 4.5f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.03f, 1.43f)
                horizontalLineToRelative(0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.58f, 1.38f)
                arcTo(3f, 3f, 0f, false, true, 3f, 14.02f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 1.96f, -2.82f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.49f, 1.42f)
                close()
            }
        }.build()
        return _BorderLeftRight20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderLeftRight20: ImageVector? = null
