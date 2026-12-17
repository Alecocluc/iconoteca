package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LeafThree24: ImageVector
    get() {
        if (_LeafThree24 != null) {
            return _LeafThree24!!
        }
        _LeafThree24 = ImageVector.Builder(
            name = "LeafThree24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 2f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.9f, 3f)
                arcToRelative(7f, 7f, 0f, false, true, 5.49f, 3.13f)
                curveToRelative(0.45f, -0.08f, 0.93f, -0.13f, 1.41f, -0.13f)
                horizontalLineToRelative(3.48f)
                lineToRelative(0.02f, -0.5f)
                verticalLineTo(3.44f)
                curveToRelative(0f, -0.8f, -0.65f, -1.44f, -1.44f, -1.44f)
                horizontalLineTo(13.5f)
                close()
                moveTo(8.43f, 18f)
                horizontalLineToRelative(-0.18f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(7.51f)
                curveToRelative(0f, -0.83f, 0.68f, -1.51f, 1.51f, -1.51f)
                horizontalLineToRelative(4.49f)
                arcToRelative(6f, 6f, 0f, false, true, 4.8f, 2.4f)
                arcToRelative(7.52f, 7.52f, 0f, false, false, -3.93f, 3.16f)
                lineTo(7.53f, 9.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(1.96f, 1.96f)
                arcToRelative(7.49f, 7.49f, 0f, false, false, 0f, 5f)
                close()
                moveTo(9f, 15.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 15.5f, 9f)
                horizontalLineToRelative(4.91f)
                curveToRelative(0.88f, 0f, 1.59f, 0.71f, 1.59f, 1.59f)
                verticalLineToRelative(4.91f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -10.54f, 5.1f)
                lineToRelative(-1.18f, 1.18f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1.18f, -1.18f)
                arcTo(6.47f, 6.47f, 0f, false, true, 9f, 15.5f)
                close()
                moveToRelative(3.18f, 4.38f)
                lineToRelative(4.6f, -4.6f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-4.6f, 4.6f)
                curveToRelative(0.3f, 0.4f, 0.66f, 0.76f, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _LeafThree24!!
    }

@Suppress("ObjectPropertyName")
private var _LeafThree24: ImageVector? = null
