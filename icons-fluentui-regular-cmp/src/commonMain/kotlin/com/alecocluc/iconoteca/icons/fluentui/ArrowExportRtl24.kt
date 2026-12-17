package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowExportRtl24: ImageVector
    get() {
        if (_ArrowExportRtl24 != null) {
            return _ArrowExportRtl24!!
        }
        _ArrowExportRtl24 = ImageVector.Builder(
            name = "ArrowExportRtl24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.24f, 4.5f)
                curveToRelative(-0.38f, 0f, -0.69f, 0.28f, -0.74f, 0.65f)
                verticalLineToRelative(13.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.49f, 0.1f)
                verticalLineTo(5.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(8.34f, 6.3f)
                lineToRelative(-0.06f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, -0.07f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.07f, 0.97f)
                lineToRelative(0.07f, 0.09f)
                lineToRelative(5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.13f, -0.97f)
                lineToRelative(-0.07f, -0.09f)
                lineToRelative(-3.71f, -3.72f)
                horizontalLineToRelative(13.67f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.75f, -0.64f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.38f, -0.28f, -0.7f, -0.65f, -0.75f)
                horizontalLineTo(4.55f)
                lineToRelative(3.73f, -3.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.07f, -0.98f)
                lineToRelative(-0.07f, -0.08f)
                lineToRelative(0.07f, 0.08f)
                close()
            }
        }.build()
        return _ArrowExportRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExportRtl24: ImageVector? = null
