package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bazel: ImageVector
    get() {
        if (_Bazel != null) {
            return _Bazel!!
        }
        _Bazel = ImageVector.Builder(
            name = "Bazel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.7473f, 23.8198f)
                lineToRelative(-5.4987f, -5.4987f)
                verticalLineToRelative(-5.5349f)
                lineToRelative(5.4987f, 5.4986f)
                verticalLineToRelative(5.535f)
                close()
                moveToRelative(-0.1036f, -17.6412f)
                lineToRelative(-0.0001f, -0.0001f)
                lineToRelative(0.1768f, -0.1768f)
                lineTo(5.9986f, 0.1799f)
                lineTo(0.1768f, 6.0018f)
                lineToRelative(0.0001f, 0.0001f)
                lineToRelative(5.8217f, 5.8271f)
                lineToRelative(5.6451f, -5.6504f)
                close()
                moveTo(0f, 6.5323f)
                verticalLineToRelative(5.5347f)
                lineToRelative(5.7486f, 5.7539f)
                verticalLineToRelative(-5.5347f)
                lineToRelative(-0.1035f, -0.1035f)
                lineToRelative(0.0001f, -0.0001f)
                lineTo(0f, 6.5323f)
                close()
                moveToRelative(17.6478f, 5.6504f)
                lineToRelative(-5.6505f, -5.6505f)
                lineToRelative(-5.6452f, 5.6504f)
                lineToRelative(5.6452f, 5.6453f)
                lineToRelative(5.6505f, -5.6452f)
                close()
                moveToRelative(0.1036f, 5.8885f)
                verticalLineToRelative(-5.2853f)
                lineToRelative(-5.5042f, 5.4991f)
                verticalLineToRelative(5.5351f)
                lineToRelative(5.5042f, -5.4991f)
                verticalLineToRelative(-0.2498f)
                close()
                moveTo(24f, 6.5323f)
                lineToRelative(-5.6451f, 5.6503f)
                lineToRelative(0.0001f, 0.0001f)
                lineToRelative(-0.1036f, 0.1035f)
                verticalLineToRelative(5.5346f)
                lineTo(24f, 12.067f)
                verticalLineTo(6.5323f)
                close()
                moveToRelative(-0.1769f, -0.5304f)
                lineToRelative(0.0001f, -0.0001f)
                lineTo(18.0014f, 0.18f)
                lineToRelative(-5.8273f, 5.822f)
                lineToRelative(5.8273f, 5.8272f)
                lineToRelative(5.8217f, -5.8273f)
                close()
            }
        }.build()
        return _Bazel!!
    }

@Suppress("ObjectPropertyName")
private var _Bazel: ImageVector? = null
