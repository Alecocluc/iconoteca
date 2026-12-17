package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MergeType: ImageVector
    get() {
        if (_MergeType != null) {
            return _MergeType!!
        }
        _MergeType = ImageVector.Builder(
            name = "MergeType",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.7f, 19.7f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-2.7f, -2.7f)
                lineTo(13.59f, 17f)
                lineToRelative(2.7f, 2.7f)
                curveToRelative(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0f)
                close()
                moveTo(8.71f, 8f)
                horizontalLineTo(11f)
                verticalLineToRelative(5.59f)
                lineToRelative(-4.71f, 4.7f)
                arcTo(0.996f, 0.996f, 0f, true, false, 7.7f, 19.7f)
                lineToRelative(4.71f, -4.7f)
                curveToRelative(0.38f, -0.38f, 0.59f, -0.88f, 0.59f, -1.41f)
                verticalLineTo(8f)
                horizontalLineToRelative(2.29f)
                curveToRelative(0.45f, 0f, 0.67f, -0.54f, 0.35f, -0.85f)
                lineToRelative(-3.29f, -3.29f)
                curveToRelative(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0f)
                lineTo(8.35f, 7.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0.85f)
                close()
            }
        }.build()
        return _MergeType!!
    }

@Suppress("ObjectPropertyName")
private var _MergeType: ImageVector? = null
