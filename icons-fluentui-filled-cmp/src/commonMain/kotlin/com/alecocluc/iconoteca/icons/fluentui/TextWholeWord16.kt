package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextWholeWord16: ImageVector
    get() {
        if (_TextWholeWord16 != null) {
            return _TextWholeWord16!!
        }
        _TextWholeWord16 = ImageVector.Builder(
            name = "TextWholeWord16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 5.75f)
                curveToRelative(-0.44f, 0f, -0.87f, 0.12f, -1.25f, 0.35f)
                verticalLineTo(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.42f, 0.34f)
                curveToRelative(0.4f, 0.27f, 0.86f, 0.41f, 1.33f, 0.41f)
                curveToRelative(1.52f, 0f, 2.75f, -1.46f, 2.75f, -3.25f)
                curveToRelative(0f, -1.8f, -1.23f, -3.25f, -2.75f, -3.25f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(-0.52f, 0f, -1.25f, -0.6f, -1.25f, -1.75f)
                curveToRelative(0f, -1.14f, 0.73f, -1.75f, 1.25f, -1.75f)
                reflectiveCurveToRelative(1.25f, 0.6f, 1.25f, 1.75f)
                curveToRelative(0f, 1.14f, -0.73f, 1.75f, -1.25f, 1.75f)
                close()
                moveTo(4.87f, 5.42f)
                horizontalLineToRelative(-0.2f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, -1.94f, 0.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.18f, 1.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.04f, 0.19f)
                curveToRelative(0.16f, -0.11f, 0.5f, -0.24f, 1.2f, -0.2f)
                curveToRelative(0.55f, 0.02f, 0.83f, 0.2f, 0.92f, 0.57f)
                curveToRelative(-0.55f, -0.1f, -1.1f, -0.13f, -1.64f, -0.07f)
                curveToRelative(-1.4f, 0.17f, -2.32f, 1.12f, -2.32f, 2.41f)
                curveToRelative(0f, 1.4f, 1.02f, 2.42f, 2.42f, 2.42f)
                curveToRelative(0.52f, 0f, 1.06f, -0.14f, 1.65f, -0.44f)
                curveToRelative(0.12f, 0.26f, 0.38f, 0.44f, 0.7f, 0.44f)
                horizontalLineToRelative(0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.74f)
                verticalLineTo(7.69f)
                curveToRelative(-0.07f, -1.35f, -0.95f, -2.2f, -2.39f, -2.27f)
                close()
                moveToRelative(0.85f, 3.64f)
                lineToRelative(0.03f, 1.08f)
                lineToRelative(-0.06f, 0.04f)
                curveToRelative(-1.45f, 0.95f, -2.44f, 0.66f, -2.44f, -0.32f)
                curveToRelative(0f, -0.53f, 0.34f, -0.84f, 1f, -0.92f)
                curveToRelative(0.48f, -0.06f, 0.98f, -0.02f, 1.47f, 0.12f)
                close()
                moveTo(1.5f, 15f)
                horizontalLineToRelative(13f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(-13f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _TextWholeWord16!!
    }

@Suppress("ObjectPropertyName")
private var _TextWholeWord16: ImageVector? = null
