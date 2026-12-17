package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CubeQuick28: ImageVector
    get() {
        if (_CubeQuick28 != null) {
            return _CubeQuick28!!
        }
        _CubeQuick28 = ImageVector.Builder(
            name = "CubeQuick28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.61f, 7.2f)
                arcToRelative(2f, 2f, 0f, false, true, 1.78f, 0f)
                lineToRelative(4.5f, 2.23f)
                arcToRelative(2f, 2f, 0f, false, true, 1.11f, 1.8f)
                verticalLineToRelative(5.55f)
                arcToRelative(2f, 2f, 0f, false, true, -1.11f, 1.79f)
                lineToRelative(-4.5f, 2.22f)
                arcToRelative(2f, 2f, 0f, false, true, -1.78f, 0f)
                lineToRelative(-4.5f, -2.22f)
                arcToRelative(2f, 2f, 0f, false, true, -1.11f, -1.8f)
                verticalLineToRelative(-5.55f)
                arcToRelative(2f, 2f, 0f, false, true, 1.11f, -1.79f)
                lineToRelative(4.5f, -2.22f)
                close()
                moveToRelative(-2.52f, 4.7f)
                curveToRelative(-0.2f, 0.36f, -0.06f, 0.81f, 0.3f, 1f)
                lineToRelative(2.36f, 1.3f)
                verticalLineToRelative(3.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(14.2f)
                lineToRelative(2.36f, -1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.72f, -1.3f)
                lineToRelative(-2.39f, 1.3f)
                lineToRelative(-2.4f, -1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, 0.3f)
                close()
                moveTo(4.75f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-2f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(4f, 18.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _CubeQuick28!!
    }

@Suppress("ObjectPropertyName")
private var _CubeQuick28: ImageVector? = null
