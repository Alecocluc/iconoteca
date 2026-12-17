package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderLeft20: ImageVector
    get() {
        if (_BorderLeft20 != null) {
            return _BorderLeft20!!
        }
        _BorderLeft20 = ImageVector.Builder(
            name = "BorderLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 8f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(3f, 11.27f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 1.96f, 2.81f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.58f, -1.38f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.5f, 14f)
                verticalLineTo(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.03f, -1.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.58f, -1.38f)
                arcTo(3f, 3f, 0f, false, false, 3f, 6f)
                verticalLineToRelative(5.27f)
                close()
                moveTo(14.55f, 4.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.88f, 0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, -0.58f)
                arcToRelative(3f, 3f, 0f, false, false, -1.77f, -1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.49f, 1.41f)
                close()
                moveToRelative(0.85f, 9.95f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.94f, 0.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.58f, 1.38f)
                arcToRelative(3f, 3f, 0f, false, false, 1.77f, -1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.41f, -0.5f)
                close()
                moveTo(8.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(8f, 16.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _BorderLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderLeft20: ImageVector? = null
