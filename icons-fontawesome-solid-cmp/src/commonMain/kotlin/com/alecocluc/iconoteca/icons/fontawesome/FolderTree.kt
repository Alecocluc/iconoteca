package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FolderTree: ImageVector
    get() {
        if (_FolderTree != null) {
            return _FolderTree!!
        }
        _FolderTree = ImageVector.Builder(
            name = "FolderTree",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 24f)
                curveTo(48f, 10.7f, 37.3f, 0f, 24f, 0f)
                reflectiveCurveTo(0f, 10.7f, 0f, 24f)
                lineTo(0f, 392f)
                curveToRelative(0f, 30.9f, 25.1f, 56f, 56f, 56f)
                lineToRelative(184f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(-184f, 0f)
                curveToRelative(-4.4f, 0f, -8f, -3.6f, -8f, -8f)
                lineToRelative(0f, -232f)
                lineToRelative(192f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, -88f)
                close()
                moveTo(336f, 224f)
                lineToRelative(192f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-82.7f, 0f)
                curveToRelative(-8.5f, 0f, -16.6f, -3.4f, -22.6f, -9.4f)
                lineToRelative(-8.6f, -8.6f)
                curveToRelative(-9f, -9f, -21.2f, -14.1f, -33.9f, -14.1f)
                lineTo(336f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                close()
                moveToRelative(0f, 288f)
                lineToRelative(192f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-82.7f, 0f)
                curveToRelative(-8.5f, 0f, -16.6f, -3.4f, -22.6f, -9.4f)
                lineToRelative(-8.6f, -8.6f)
                curveToRelative(-9f, -9f, -21.2f, -14.1f, -33.9f, -14.1f)
                lineTo(336f, 288f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                close()
            }
        }.build()
        return _FolderTree!!
    }

@Suppress("ObjectPropertyName")
private var _FolderTree: ImageVector? = null
