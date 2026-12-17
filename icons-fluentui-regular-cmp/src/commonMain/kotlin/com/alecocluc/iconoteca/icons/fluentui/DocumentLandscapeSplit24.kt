package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentLandscapeSplit24: ImageVector
    get() {
        if (_DocumentLandscapeSplit24 != null) {
            return _DocumentLandscapeSplit24!!
        }
        _DocumentLandscapeSplit24 = ImageVector.Builder(
            name = "DocumentLandscapeSplit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 6f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(13f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(6f)
                close()
                moveTo(12f, 18.5f)
                verticalLineToRelative(-13f)
                horizontalLineToRelative(2f)
                verticalLineTo(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(3.5f, -11.88f)
                lineToRelative(3.88f, 3.88f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(6.62f)
                close()
                moveToRelative(5.91f, 3.8f)
                lineTo(15.6f, 4.58f)
                arcTo(2f, 2f, 0f, false, false, 14.17f, 4f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-6.17f)
                curveToRelative(0f, -0.52f, -0.22f, -1.05f, -0.59f, -1.42f)
                close()
            }
        }.build()
        return _DocumentLandscapeSplit24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLandscapeSplit24: ImageVector? = null
