package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderTop20: ImageVector
    get() {
        if (_BorderTop20 != null) {
            return _BorderTop20!!
        }
        _BorderTop20 = ImageVector.Builder(
            name = "BorderTop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 16.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
                moveTo(8.73f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -2.81f, 1.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, 0.58f)
                lineToRelative(0.03f, -0.07f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 4.5f)
                horizontalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.43f, 1.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, -0.58f)
                arcTo(3f, 3f, 0f, false, false, 14f, 3f)
                horizontalLineTo(8.73f)
                close()
                moveToRelative(6.67f, 11.55f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.94f, 0.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.58f, 1.38f)
                arcToRelative(3f, 3f, 0f, false, false, 1.77f, -1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.41f, -0.49f)
                close()
                moveToRelative(-9.95f, 0.85f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.88f, -0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.38f, 0.58f)
                arcToRelative(3f, 3f, 0f, false, false, 1.77f, 1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.5f, -1.41f)
                close()
                moveTo(17f, 8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.5f)
                close()
                moveTo(3.75f, 8f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _BorderTop20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderTop20: ImageVector? = null
