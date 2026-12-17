package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Reward12: ImageVector
    get() {
        if (_Reward12 != null) {
            return _Reward12!!
        }
        _Reward12 = ImageVector.Builder(
            name = "Reward12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.25f, 1f)
                curveTo(1.56f, 1f, 1f, 1.56f, 1f, 2.25f)
                verticalLineToRelative(1.16f)
                curveToRelative(0f, 0.55f, 0.3f, 1.05f, 0.77f, 1.31f)
                lineToRelative(2.88f, 1.6f)
                arcToRelative(3f, 3f, 0f, true, false, 2.7f, 0f)
                lineToRelative(2.88f, -1.6f)
                curveToRelative(0.47f, -0.26f, 0.77f, -0.76f, 0.77f, -1.3f)
                verticalLineTo(2.24f)
                curveTo(11f, 1.56f, 10.44f, 1f, 9.75f, 1f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(2f, 2.25f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineTo(4f)
                verticalLineToRelative(2.82f)
                lineToRelative(-1.74f, -0.97f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 3.4f)
                verticalLineTo(2.25f)
                close()
                moveToRelative(3f, 3.12f)
                verticalLineTo(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3.37f)
                lineToRelative(-1f, 0.56f)
                lineToRelative(-1f, -0.56f)
                close()
                moveToRelative(3f, -0.55f)
                verticalLineTo(2f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineToRelative(1.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.26f, 0.44f)
                lineTo(8f, 4.82f)
                close()
                moveTo(8f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _Reward12!!
    }

@Suppress("ObjectPropertyName")
private var _Reward12: ImageVector? = null
