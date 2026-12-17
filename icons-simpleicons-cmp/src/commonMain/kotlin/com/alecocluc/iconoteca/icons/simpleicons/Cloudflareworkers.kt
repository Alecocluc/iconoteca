package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cloudflareworkers: ImageVector
    get() {
        if (_Cloudflareworkers != null) {
            return _Cloudflareworkers!!
        }
        _Cloudflareworkers = ImageVector.Builder(
            name = "Cloudflareworkers",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.213f, 0.063f)
                lineToRelative(8.879f, 12.136f)
                lineToRelative(-8.67f, 11.739f)
                horizontalLineToRelative(2.476f)
                lineToRelative(8.665f, -11.735f)
                lineToRelative(-8.89f, -12.14f)
                close()
                moveToRelative(4.728f, 0f)
                lineToRelative(9.02f, 11.992f)
                lineToRelative(-9.018f, 11.883f)
                horizontalLineToRelative(2.496f)
                lineTo(24f, 12.656f)
                verticalLineToRelative(-1.199f)
                lineTo(15.434f, 0.063f)
                close()
                moveTo(7.178f, 2.02f)
                lineTo(0.01f, 11.398f)
                lineToRelative(-0.01f, 1.2f)
                lineToRelative(7.203f, 9.644f)
                lineToRelative(1.238f, -1.676f)
                lineToRelative(-6.396f, -8.556f)
                lineToRelative(6.361f, -8.313f)
                close()
            }
        }.build()
        return _Cloudflareworkers!!
    }

@Suppress("ObjectPropertyName")
private var _Cloudflareworkers: ImageVector? = null
