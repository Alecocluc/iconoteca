package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpload24: ImageVector
    get() {
        if (_ArrowUpload24 != null) {
            return _ArrowUpload24!!
        }
        _ArrowUpload24 = ImageVector.Builder(
            name = "ArrowUpload24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 3.51f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(13f)
                close()
                moveTo(11.65f, 22f)
                horizontalLineToRelative(0.1f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.74f, -0.64f)
                lineToRelative(0.01f, -0.1f)
                verticalLineTo(7.56f)
                lineToRelative(3.72f, 3.72f)
                curveToRelative(0.27f, 0.27f, 0.68f, 0.29f, 0.98f, 0.07f)
                lineToRelative(0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.07f, -0.98f)
                lineToRelative(-0.07f, -0.08f)
                lineToRelative(-5f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.97f, -0.07f)
                lineToRelative(-0.09f, 0.07f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.98f, 1.13f)
                lineToRelative(0.08f, -0.07f)
                lineTo(11f, 7.58f)
                verticalLineToRelative(13.67f)
                curveToRelative(0f, 0.38f, 0.28f, 0.7f, 0.65f, 0.75f)
                close()
            }
        }.build()
        return _ArrowUpload24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpload24: ImageVector? = null
