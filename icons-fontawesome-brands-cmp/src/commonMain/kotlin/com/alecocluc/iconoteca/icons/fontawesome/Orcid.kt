package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Orcid: ImageVector
    get() {
        if (_Orcid != null) {
            return _Orcid!!
        }
        _Orcid = ImageVector.Builder(
            name = "Orcid",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(294.7f, 188.2f)
                lineToRelative(-45.9f, 0f)
                lineToRelative(0f, 153.8f)
                lineToRelative(47.5f, 0f)
                curveToRelative(67.6f, 0f, 83.1f, -51.3f, 83.1f, -76.9f)
                curveToRelative(0f, -41.6f, -26.5f, -76.9f, -84.7f, -76.9f)
                close()
                moveTo(256f, 8f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, 496f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, -496f)
                close()
                moveTo(175.2f, 368.8f)
                lineToRelative(-29.8f, 0f)
                lineToRelative(0f, -207.5f)
                lineToRelative(29.8f, 0f)
                lineToRelative(0f, 207.5f)
                close()
                moveTo(160.3f, 98.5f)
                arcToRelative(19.6f, 19.6f, 0f, true, true, 0f, 39.2f)
                arcToRelative(19.6f, 19.6f, 0f, true, true, 0f, -39.2f)
                close()
                moveTo(300f, 369f)
                lineToRelative(-81f, 0f)
                lineToRelative(0f, -207.7f)
                lineToRelative(80.6f, 0f)
                curveToRelative(76.7f, 0f, 110.4f, 54.8f, 110.4f, 103.9f)
                curveToRelative(0f, 53.3f, -41.7f, 103.9f, -110f, 103.9f)
                close()
            }
        }.build()
        return _Orcid!!
    }

@Suppress("ObjectPropertyName")
private var _Orcid: ImageVector? = null
