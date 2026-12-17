package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader1Lines20: ImageVector
    get() {
        if (_TextHeader1Lines20 != null) {
            return _TextHeader1Lines20!!
        }
        _TextHeader1Lines20 = ImageVector.Builder(
            name = "TextHeader1Lines20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 8.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.58f, -0.73f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -0.84f, 0.39f)
                arcToRelative(2.96f, 2.96f, 0f, false, true, -1.17f, 1.17f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, -0.33f, 1f)
                curveToRelative(0.19f, 0.38f, 0.64f, 0.53f, 1.01f, 0.34f)
                curveToRelative(0.04f, -0.02f, 0.2f, -0.1f, 0.41f, -0.25f)
                verticalLineToRelative(3.58f)
                close()
                moveTo(2.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(2f, 16.25f)
                curveToRelative(0f, -0.42f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0.75f, -4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
            }
        }.build()
        return _TextHeader1Lines20!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader1Lines20: ImageVector? = null
